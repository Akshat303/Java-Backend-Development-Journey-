package com.linkedlist1;

import java.util.LinkedList;

class Playlist
{

	private LinkedList<String> songs;

	public Playlist()
		{
			songs = new LinkedList<>();
		}

	// Add song at beginning
	public void addSongAtBeginning(String songName)
	{
		songs.addFirst(songName);
	}

	// Add song at end
	public void addSongAtEnd(String songName)
	{
		songs.addLast(songName);
	}

	// Remove song
	public void removeSong(String songName)
	{

		if (songs.remove(songName))
		{
			System.out.println(songName + " removed successfully.");
		}
		else
		{
			System.out.println(songName + " not found.");
		}
	}

	// Display playlist
	public void displayPlaylist()
	{

		System.out.println("\nPlaylist:");

		for (String song : songs)
		{
			System.out.println(song);
		}
	}

	// Get first song
	public String getFirstSong()
	{
		return songs.getFirst();
	}

	// Get last song
	public String getLastSong()
	{
		return songs.getLast();
	}

	// Total songs
	public int totalSongs()
	{
		return songs.size();
	}
}