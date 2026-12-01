package com.linkedlist1;

public class PlaylistApp
{

	public static void main(String[] args)
	{

		Playlist playlist = new Playlist();

		// Add songs
		playlist.addSongAtEnd("Shape Of You");
		playlist.addSongAtEnd("Believer");
		playlist.addSongAtEnd("Perfect");
		playlist.addSongAtEnd("Despacito");

		System.out.println("Initial Playlist");
		playlist.displayPlaylist();

		// Add first
		playlist.addSongAtBeginning("Animals");

		// Add last
		playlist.addSongAtEnd("Faded");

		// Remove song
		playlist.removeSong("Perfect");

		System.out.println("\nUpdated Playlist");
		playlist.displayPlaylist();

		System.out.println("\nFirst Song : " + playlist.getFirstSong());

		System.out.println("Last Song : " + playlist.getLastSong());

		System.out.println("Total Songs : " + playlist.totalSongs());
	}
}