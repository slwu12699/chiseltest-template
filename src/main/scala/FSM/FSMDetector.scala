
package FSM
import chisel3._
import chisel3.util._

class FSMDetector extends Module {
  val io = IO(new Bundle {
    val in  = Input(Bool())
    val out = Output(Bool())
  })

  // 使用傳統的狀態定義方式，確保 3.5.5 絕對能過
  val sNone :: s1 :: s11 :: Nil = Enum(3)
  val state = RegInit(sNone)

  state := state // 預設維持原狀

  switch(state) {
    is(sNone) {
      when(io.in) { state := s1 }
    }
    is(s1) {
      when(io.in) { state := s11 }
      .otherwise { state := sNone }
    }
    is(s11) {
      when(!io.in) { state := sNone }
      .otherwise { state := s11 }
    }
  }

  io.out := (state === s11) && !io.in
}


object FSMDetector extends App 
{
    // implicit val params: Config = (new CoreConfig).toInstance
    emitVerilog(new FSMDetector(), Array(
        //"--emission-options=disableMemRandomization,disableRegisterRandomization",
        "--target-dir=generated",
        //"--full-stacktrace" 
    ))
    // (new chisel3.stage.ChiselStage).emitSystemVerilog(new myTest())
}