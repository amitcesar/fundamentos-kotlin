package aula_27_interfaces


data class Document(val text: String){

}

interface Printer {
    fun print(text: String): Document
    val printerType: String
}


interface TextConverter {
    val defaultText : String
        get() = "Desconhecido"
    fun convert(text:String, printerType: String): String{
        return text.ifEmpty { defaultText }
    }

}

class PdfPrinter: Printer, TextConverter {
    override fun print(text: String): Document {
        convert(text = text, printerType = printerType)
        println("PDF printing... $text")
        return Document(text)
    }

    override val printerType: String
        get() = "PDF"

    override fun convert(text: String, printerType: String): String {
        println("Convertendo text '$text' para o tipo $printerType")
        return text
    }

}

class WordPrinter: Printer, TextConverter {
    override fun print(text: String): Document {
        convert(text = text, printerType = printerType)
        println("Word printing... $text")
        return Document(text)
    }

    override val printerType: String
        get() = "Word"

    override fun convert(text: String, printerType: String): String {
        println("Convertendo '$text' para o tipo $printerType")
        return text
    }
}

fun main(){
    val pdfprinter = PdfPrinter()
    val pdfDocument: Document = pdfprinter.print("Kotlin aqui vou eu from PDF")

    val wordPrinter = WordPrinter()
    val wordDocument: Document = wordPrinter.print("Kotlin aqui vou eu from WORD")


}