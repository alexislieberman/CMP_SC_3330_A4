package edu.oop.guild.log;

import java.util.List;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;

// a singleton instance with a log of string entries

public class GuildLog {
	private static final GuildLog instance = new GuildLog();
	private final List<String> entries = new ArrayList<>();
	 
	private GuildLog() {}
	
	public static GuildLog getInstance() {
		return instance;
	}
	
	public void record(String entry) {
		entries.add(Objects.requireNonNull(entry, "entry cannot be null")); //throws nullpointer exception
	}
	
	public int size() {
		return entries.size();
	}
	
	public List<String> entries(){
		return Collections.unmodifiableList(entries);
	}
	
	public void clear() {
	    entries.clear();
	}
	
	
}

