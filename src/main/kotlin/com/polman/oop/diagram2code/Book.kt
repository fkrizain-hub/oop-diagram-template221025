package com.polman.oop.diagram2code

class Book(
    val id:String,
    val title:String,
    val author:String,
    val year:Int,
    val totalCount:Int
):Loanable {
    private var availableCount:Int = totalCount

    init{
        require(id.isNotBlank()) { "id must not be blank" }
        require(title.isNotBlank()) { "title must not be blank" }
        require(author.isNotBlank()) { "author must not be blank" }
        require(year in 1400..2100) { "year must be 1400 or 2100" }
        require(totalCount >= 0){"totalCount must be 0 or greater"}
         availableCount = totalCount
        }
    fun inStock():Boolean {
        if(availableCount > 0){
            return true
        }else{
            return false
        }
    }

    override fun loan(to: Member): Boolean {
        if(inStock()){
            availableCount--
            return true
        }else{
            return false
        }
    }
    fun returnOne(){
        if(availableCount>=totalCount){
            throw IllegalArgumentException("Stock is full. Can't return book: '$title'.")
        }
        availableCount++
        println("Book '$title' loaned! stock: $availableCount' / $totalCount")
    }
    fun available():Int{
        return availableCount
    }
    fun info():String{
        return "Book [ID: $id, Title:$title, Author: $author, year: $year, stock: $availableCount/$totalCount]"
    }

}
