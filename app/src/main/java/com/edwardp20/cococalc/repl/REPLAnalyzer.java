package com.edwardp20.cococalc.repl;
/**
* REPLAnalyzer
* 
* Copyright (C) 2026 edwardp20 <zhangxixi201268@outlook.com>
* 
* This program is free software: you can redistribute it and/or modify
* it under the terms of the GNU General Public License as published by
* the Free Software Foundation, either version 3 of the License, or
* (at your option) any later version.
* 
* This program is distributed in the hope that it will be useful,
* but WITHOUT ANY WARRANTY; without even the implied warranty of
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
* GNU General Public License for more details.
* 
* You should have received a copy of the GNU General Public License
* along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/
import java.util.ArrayList;

//暂时还不能引入这个类，因为还没有写
//import com.edwardp20.cococalc.config.CocoConfig;

public class REPLAnalyzer {
    //TODO:实现将parse结果和实际设置的转换
    public static void set(String parameterLine) {
        ArrayList<String> arr = JlineTalker.split(parameterLine);
        //先打印看看切得对不对
        System.out.println(arr);
    }
}