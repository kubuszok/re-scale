// sbt-kubuszok bundles sbt-git, sbt-scalafmt, sbt-scoverage, sbt-commandmatrix, sbt-pgp, sbt-mima-plugin,
// sbt-ide-settings, sbt-scalajs and sbt-scala-native (0.5.12, raised below); sbt 2 has projectMatrix built in.
addSbtPlugin("com.kubuszok" % "sbt-kubuszok" % "0.2.5")

// Scala Native 0.5.13 over sbt-kubuszok's 0.5.12. With 0.5.12 the native test runner aborted (signal 6)
// on every macOS x86_64 run: a Cats Effect WorkerThread read a garbage object. 0.5.13 fixes the x86_64
// safepoint trampoline (#5098) and GC roots in callee-saved registers (#5159). Drop this line once
// sbt-kubuszok bundles 0.5.13 or later.
addSbtPlugin("org.scala-native" % "sbt-scala-native" % "0.5.13")
