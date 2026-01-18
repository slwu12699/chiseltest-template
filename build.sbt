scalaVersion := "2.13.10"

// 1. 修正版本：使用穩定的 3.5.6 組合
val chiselVersion = "3.5.6"

libraryDependencies ++= Seq(
  "edu.berkeley.cs" %% "chisel3"    % chiselVersion,
  "edu.berkeley.cs" %% "chiseltest" % "0.5.6" % "test" // 提升到 0.5.6 匹配 3.5.6
)

addCompilerPlugin("edu.berkeley.cs" %% "chisel3-plugin" % chiselVersion cross CrossVersion.full)

// 2. 解決 ClassLoader 報錯 (錯誤訊息最後建議的解決方案)
Test / classLoaderLayeringStrategy := ClassLoaderLayeringStrategy.Flat

// 3. 注入 Verilator 的 C++ 標準環境變數
Test / envVars := Map("VERILATOR_FLAGS" -> "-CFLAGS -std=c++14")

// 你原本的 Options 保留
scalacOptions ++= Seq(
  "-deprecation",
  "-encoding", "UTF-8",
  "-feature",
  "-unchecked",
  "-language:reflectiveCalls",
  "-Ymacro-annotations",
)