package com.polman.oop.diagram2code

abstract class Person (
     val id: String, name: String
     ){
    var name: String = name
     set(value) {
         validateName(value)
         field = value.trim()
     }
    init{
        require(id.isNotBlank()) { "id must not be blank" }
        validateName(name)
    }
    protected fun validateName(n:String){
        require(n.isNotBlank()) { "name must not be blank" }
        require(n.trim().length in 2..100){"name must have between 2 and 100"}
    }
    abstract fun showInfo():String
    abstract fun calculateFee(daysLate:Int):Double
}