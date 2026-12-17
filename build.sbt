name := "scala-compress"
version := "1.0.3"
organization := "com.github.gekomad"
scalaVersion := "3.9.0"

crossScalaVersions := Seq("2.10.7", "2.11.12", "2.12.21", "2.13.18", "3.9.0")

libraryDependencies += "org.apache.commons" % "commons-compress" % "1.28.0"
libraryDependencies += "org.lz4"            % "lz4-java"         % "1.8.1"
libraryDependencies += "org.tukaani"        % "xz"               % "1.13"
libraryDependencies += "com.github.luben"   % "zstd-jni"         % "1.6.0-2"
libraryDependencies += "org.scalatest"      %% "scalatest"       % "3.2.20" % Test
