package com.whatsforcoocking.userservice.extentions

fun String.isValidEmail() : Boolean{
    return this.contains("@") && this.length >= 5 && this.length <= 255
}