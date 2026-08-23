fun convert(names : Array<String?>){

    //TODO
    //convert the name in array into uppercase -
    //use explicitly null check , safe call operator , elvis operator ,
    //assertion operator


    fun convert(names: Array<String?>) {

        for (name in names) {

            // 1. Explicit null check
            if (name != null) {

                // 2. Assertion operator
                val name1 = name!!

                // 3. Safe call operator
                val upperName = name1?.uppercase()

                // 4. Elvis operator
                val result = upperName ?: "UNKNOWN"

                println(result)
            } else {
                println("UNKNOWN")
            }
        }
    }

}

fun main() {

    convert(names = arrayOf("john" , null , "merry" , "robert"))
}