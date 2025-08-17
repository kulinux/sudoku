case class Sudoku(args: Int*):
  def solve(): Set[Sudoku] =

    println("START")

    val missing = 1 to args.length filterNot (args.contains)

    val replaced = missing.foldLeft(args) { (acc, value) =>
      println(s"Pruebo $acc con $value")
      replace(acc, value)
    }

    println(s"END $replaced")

    Set(Sudoku(replaced*))

  private def replace(args: Seq[Int], value: Int): Seq[Int] =
    val index = args.indexOf(0)
    println(s"index $index of $args")
    args.zipWithIndex.map { case (v, i) =>
      if i == index then value else v
    }
