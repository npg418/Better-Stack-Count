plugins {
    alias(libs.plugins.moddev)
    `maven-publish`
}

version = "${project.property("mod_version")}-${libs.versions.minecraft.get()}"
group = project.property("maven_group")!!

val modId = group.toString().split(".").last()

base {
    archivesName = project.property("archives_base_name").toString()
}

java.toolchain.languageVersion = JavaLanguageVersion.of(21)

neoForge {
    version = libs.versions.neoforge.get()

    validateAccessTransformers = true

    runs {
        register("client") {
            client()
        }
    }

    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }
}

val generateModMetaData = tasks.register<ProcessResources>("generateModMetadata") {
    description = "Generate mod metadata file from template"

    val replaceProperties = mapOf(
        "version" to project.version,
        "minecraft_version" to libs.versions.minecraft.get(),
        "neo_version" to libs.versions.neoforge.get(),
        "mod_id" to modId,
        "mod_name" to base.archivesName.get()
    )

    inputs.properties(replaceProperties)
    expand(replaceProperties)
    from("src/main/templates")
    into("build/generated/sources/modMetadata")
}

sourceSets.main.get().resources.srcDir(generateModMetaData)
neoForge.ideSyncTask(generateModMetaData)

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.jar {
    from("LICENCE") {
        rename { "${it}_${base.archivesName}" }
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = project.property("archives_base_name").toString()
            from(components["java"])
        }
    }
}
