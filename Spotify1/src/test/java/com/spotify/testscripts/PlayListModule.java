package com.spotify.testscripts;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
//import org.openqa.selenium.Keys;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.spotify.generic.BaseClass;
@Listeners(com.spotify.generic.ListenerImplementation.class)
public class PlayListModule extends BaseClass{
	@Test
	public void addSongToPlaylist() throws EncryptedDocumentException, IOException {
		String songName = futlis.getExcelDate("PlaylistModule", 1, 1);
		System.out.println(songName);
		//home.getSearchSongTbx().sendKeys("Pesamale",Keys.ENTER);
		home.getSelectSongNameLink().sendKeys("Pesamale");
		home.getSongMoreOptionsThreeDots().click();
		home.getSongAddToPlaylistLink().click();
		home.getSongAddToNewPlaylistLink().click();
		home.getPlaylistLink().click();
		home.getSongMoreOptionsThreeDotsInPlaylist().click();
		home.getDeleteLink().click();
		home.getDeleteBtn().click();
	}
}
