package com.polman.oop.diagram2code

class Librarian(
    id: String,name:String,val staffCode:String):Person(id,name) {
    init{
    require(staffCode.isNotBlank()) { "Staff code must not be empty" }
    }
    override fun showInfo():String{
        return "Librarian: [ID: $id, name: $name, staffCode: $staffCode]"
    }
    override fun calculateFee(daysLate:Int):Double{
    return 0.0
    }
}