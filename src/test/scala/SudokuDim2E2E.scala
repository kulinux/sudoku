import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.*
import org.scalatest.matchers.should.Matchers

class SudokuDim2E2E extends AnyFeatureSpec with GivenWhenThen with Matchers: 
  info("2 x 2 dimension and number from 1 to 4 and just one square")

  feature("Gess next number in Sudoku"):
    scenario("Gess one next number in Sudoku with 2x2 dimension and 1 square") {
      Given("A Sudoku with 2x2 dimension and 1 square")
      val sudoku = Sudoku(
        1, 2,
        3, 0 
      )

      When("I guess the next number")
      val solved = sudoku.solve()

      Then("The result should be the next number in the sequence")
      val expected = Set(
        Sudoku(
          1, 2,
          3, 4 
        )
      )

      solved shouldBe(expected)
    }

    scenario("Gess several solutions in Sudoku with 2x2 dimension and 1 square") {
      Given("A Sudoku with 2x2 dimension and 1 square")
      val sudoku = Sudoku(
        1, 2,
        0, 0 
      )

      When("I guess the next number")
      val solved = sudoku.solve()

      val expected = Set(
        Sudoku(
          1, 2,
          3, 4 
        ),
        Sudoku(
          1, 2,
          4, 3 
        )
      )
      Then("The result should be the next number in the sequence")
      solved shouldBe(expected)
    }

