package vn.ute.udn.kt05.helper

fun String.chuanHoaTen_2130() : String=trim().replace(Regex("\\s+"),"")
object QuyTacSach_2130
{
    fun taoMaSaxh_2130(soThuTu:Int):String="s$soThuTu"
    
}