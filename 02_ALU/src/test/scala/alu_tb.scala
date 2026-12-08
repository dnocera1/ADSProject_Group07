// ADS I Class Project
// Pipelined RISC-V Core with Hazard Detection and Resolution
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 10/31/2025 by Tobias Jauch (tobias.jauch@rptu.de)

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

import Assignment02._

// Test ADD operation
class ALUAddTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Add_Tester" should "test ADD operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)
      //ADD      
      //Add Test 
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(20.U)
      dut.clock.step(1)

      //Add Wraparound Test (Unsigned)
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("h00000001".U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Add Wraparound Test (Signed) 
      dut.io.operandA.poke("h7FFFFFFF".U)
      dut.io.operandB.poke("h00000001".U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)
      
    }
  }
}

class ALUSubTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Sub_Tester" should "test SUB operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //Sub Test 
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)
      
      //Sub Wraparound Test (Unsigned)
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Sub Wraparound Test (Signed)
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect("h7FFFFFFF".U)
      dut.clock.step(1)
      
    }
  }
}


class ALUAndTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_And_Tester" should "test AND operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //And Test All 1s
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)
      
      //And Test All 0s
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)

      //And Test All 1 & All 0 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)

      //And Test Alternating 
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("h55555555".U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)

    }
  }
}


class ALUOrTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Or_Tester" should "test OR operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //Or Test All 1s
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)
      
      //Or Test All 0s
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)

      //Or Test 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Or Test Alternating 
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("h55555555".U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

    }
  }
}


class ALUXorTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Xor_Tester" should "test XOR operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //Xor Test All 1s
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      
      //Xor Test All 0s
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)

      //Xor Test 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Xor Test Alternating 
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("h55555555".U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

    }
  }
}

class ALUSllTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Sll_Tester" should "test SLL operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //Sll Shift by 0  
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Sll Shift by 1
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("hFFFFFFFE".U)
      dut.clock.step(1)

      //Sll Shift by 31 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)

      //Sll Shift by 32 = 0 (bottom 5 bits only)
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(32.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Sll Shift by 33 = 1 
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("h2468ACF0".U)
      dut.clock.step(1)

      //Sll Shift by > 32 all bits filled (bottom 5 bits sanity check)
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFE1".U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("hFFFFFFFE".U)
      dut.clock.step(1)
    }
  }
}


class ALUSrlTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Srl_Tester" should "test SRL operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)
    
      //Srl Shift by 0  
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Srl Shift by 1 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("h7FFFFFFF".U)
      dut.clock.step(1)

      //Srl Shift by 31  
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("h00000001".U)
      dut.clock.step(1)

      //Srl Shift by 32  
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(32.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)
    
      //Srl Shift by 33 = 1 
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("h091A2B3C".U)
      dut.clock.step(1)

      //Srl Shift by > 32 all bits filled (bottom 5 bits sanity check)
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFE1".U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("h7FFFFFFF".U)
      dut.clock.step(1)
    
    }
  }
}


class ALUSraTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Sra_Tester" should "test SRA operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)
    
      //Sra Shift by 0
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)

      //Sra Shift by 1
      dut.io.operandA.poke("hF000000F".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("hF8000007".U)
      dut.clock.step(1)

      //Sra Shift by 1 positive
      dut.io.operandA.poke("h7FFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("h3FFFFFFF".U)
      dut.clock.step(1)

      //Sra Shift by 31
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Sra Shift by 32 = 0 (bottom 5 bits only)
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(32.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)

      //Sra Shift by 33 = 1
      dut.io.operandA.poke("h87654321".U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("hC3B2A190".U)
      dut.clock.step(1)

      //Sra Shift by > 32 all bits filled (bottom 5 bits sanity check)
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke("hFFFFFFE1".U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect("hC0000000".U)
      dut.clock.step(1)
    
    }
  }
}


class ALUSltTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Slt_Tester" should "test SLT operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)
    
      //Slt 5 < 10 
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //Slt 10 < 5 
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(5.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Slt 5 < 5 equal case 
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(5.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Slt -1 < 1 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)
      
      //Slt 1 < -1 
      dut.io.operandA.poke(1.U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Slt -2 < -1 
      dut.io.operandA.poke("hFFFFFFFE".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //slt extreme
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke("h7FFFFFFF".U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //slt extreme swapped
      dut.io.operandA.poke("h7FFFFFFF".U)
      dut.io.operandB.poke("h80000000".U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

    }
  }
}


class ALUSltuTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Sltu_Tester" should "test SLTU operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)
    
      //Sltu 5 < 10 
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //Sltu 10 < 5 
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(5.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Sltu 5 < 5 equal case 
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(5.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Sltu (2^32 - 1) < 1 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)
      
      //Sltu 1 < (2^32 - 1)
      dut.io.operandA.poke(1.U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //Sltu (2^32 - 2) < (2^32 - 1) 
      dut.io.operandA.poke("hFFFFFFFE".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(1.U)
      dut.clock.step(1)

      //Sltu (2^32 - 1) < (2^32 - 2) 
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFE".U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

    }
  }
}


class ALUPassbTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Passb_Tester" should "test PASSB operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //Passb 
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Passb B = 0
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //Passb B = all 1s
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)

      //Passb negative check 
      dut.io.operandA.poke("h7FFFFFFF".U)
      dut.io.operandB.poke("h80000000".U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)

    }
  }
}
