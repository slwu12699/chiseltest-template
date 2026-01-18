package FSM // 確保 package 名稱與目錄結構一致

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class FSMDetectorTest extends AnyFlatSpec with ChiselScalatestTester {
  "FSMDetector" should "work with Verilator" in {
    // 使用 VerilatorBackendAnnotation
    test(new FSMDetector).withAnnotations(Seq(VerilatorBackendAnnotation, WriteVcdAnnotation)) { dut =>
      dut.io.in.poke(true.B)
      dut.clock.step(1)
      dut.io.in.poke(true.B)
      dut.clock.step(1)
      dut.io.in.poke(false.B)
      // 檢查輸出
      dut.io.out.expect(true.B)
      dut.clock.step(1)
    }
  }
}