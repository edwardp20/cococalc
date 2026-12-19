package com.edwardp20.cococalc.repl;
/**
* JlineTalker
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
import org.jline.reader.impl.DefaultParser;
import org.jline.reader.Parser;
import org.jline.reader.ParsedLine;

import java.util.ArrayList;

public class JlineTalker {
    
    public static DefaultParser jlineParserInstance = new DefaultParser();
    
    public static ArrayList<String> split(String line) {
        //事实上，这个parse()返回的是一个ArgumentList
        ParsedLine tmpArr = jlineParserInstance.parse(line,line.length(),Parser.ParseContext.ACCEPT_LINE);
        //需要转换
        ArrayList<String> arrForReturn = new ArrayList<String>(tmpArr.words());
        return arrForReturn;
    }

    
}