// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

package readserial

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec


/** 
  *read serial tester
  */
class ReadSerialTester extends AnyFlatSpec with ChiselScalatestTester {

  "ReadSerial" should "work" in {
    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
    
      //Test 1 
      dut.io.reset_n.poke(1.U)
      // check valid stays low when idle 
      dut.io.rxd.poke(1.U)
      dut.io.valid.expect(0.U)
      dut.clock.step(1)
      dut.io.rxd.poke(1.U)
      dut.io.valid.expect(0.U)
      dut.io.rxd.poke(0.U)
      dut.clock.step(1)
      // check that valid stays low for the whole byte
      val bits = Seq(1, 0, 1, 0, 1, 0, 1, 1)
      for (a <- bits) { 
        dut.io.rxd.poke(a.U)
        dut.io.valid.expect(0.U)
        dut.clock.step(1)
      }
      //check we got the right sequence and valid is now high after byte 
      dut.io.valid.expect(1.U)
      dut.io.data.expect("b10101011".U)

      //Test 2 
      dut.io.rxd.poke(1.U)
      dut.clock.step(1)
      dut.io.valid.expect(0.U)
      // Check if we handle reset while busy correctly
      dut.io.rxd.poke(0.U)
      dut.clock.step(1)
      val bits2 = Seq(0, 1, 0, 1) // only half a byte, then reset
      for (b <- bits2) {
        dut.io.rxd.poke(b.U)
        dut.io.valid.expect(0.U)
        dut.clock.step(1)
      }
      dut.io.reset_n.poke(0.U)
      dut.clock.step(1)
      dut.io.valid.expect(0.U) // Expect valid to stay low after reset
      dut.io.reset_n.poke(1.U)
      // See if we recover and dont keep old data from pre-reset
      dut.io.rxd.poke(1.U)
      dut.clock.step(1)
      dut.io.valid.expect(0.U)
      dut.io.rxd.poke(0.U)
      dut.clock.step(1)
      
      val bits3 = Seq(1, 1, 1, 1, 0, 0, 0, 0)
      for (c <- bits3) { 
        dut.io.rxd.poke(c.U)
        dut.io.valid.expect(0.U)
        dut.clock.step(1)
      }
      //check we got the right sequence and valid is now high after byte 
      dut.io.valid.expect(1.U)
      dut.io.data.expect("b11110000".U)

      dut.io.rxd.poke(0.U)
      dut.io.valid.expect(1.U)
      dut.io.data.expect("b11110000".U)
      dut.clock.step(1)

      val bits4 = Seq(1, 1, 0, 0, 1, 1, 0, 0)
      for (d <- bits4) {
        dut.io.rxd.poke(d.U)
        dut.io.valid.expect(0.U)
        dut.clock.step(1)
      }
      dut.io.valid.expect(1.U)
      dut.io.data.expect("b11001100".U)
      dut.io.rxd.poke(1.U)
      dut.clock.step(1)
      dut.io.valid.expect(0.U)
        }
    } 
}

