plugins{
    kotlin("jvm") version "2.0.0"
    application
}
repositories {
    mavenCentral()
}

dependencies{
    //tambahkan junit disini jika nanti pakai unit test
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}
tasks.withType<Test> {
    useJUnitPlatform()
}
tasks.test{
    useJUnitPlatform()
}
kotlin{
    jvmToolchain(21)
}

application{
    mainClass.set("com.polman.oop.diagram2code.MainCheckKt")
}