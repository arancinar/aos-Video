package com.archos.mediacenter.video.player;

import android.app.Application;
import android.net.Uri;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(application = Application.class, manifest = Config.NONE, sdk = 30)
public class MissingMediaLocationTest {
    @Test
    public void fileUriShowsTheDirectoryContainingTheMissingVideo() {
        Uri uri = Uri.fromFile(new File("/storage/ABCD-1234/Movies/video.mkv"));

        assertEquals("/storage/ABCD-1234/Movies",
                PlayerActivity.getMissingDirectoryPath(uri, null));
        assertEquals("ABCD-1234", PlayerActivity.getMissingDriveIdentifier(uri, null));
    }

    @Test
    public void schemeLessMediaPathShowsItsParentDirectory() {
        Uri uri = Uri.parse("/storage/ABCD-1234/Movies/video.mkv");

        assertEquals("/storage/ABCD-1234/Movies",
                PlayerActivity.getMissingDirectoryPath(uri, null));
    }

    @Test
    public void missingUriUsesThePlayerFilePath() {
        File file = new File("/storage/ABCD-1234/Movies/video.mkv");

        assertEquals("/storage/ABCD-1234/Movies",
                PlayerActivity.getMissingDirectoryPath(null, file));
        assertEquals("ABCD-1234", PlayerActivity.getMissingDriveIdentifier(null, file));
    }

    @Test
    public void contentUriUsesThePlayersLocalFilePathWhenAvailable() {
        Uri uri = Uri.parse("content://media/external/video/media/42");
        File file = new File("/storage/ABCD-1234/Movies/video.mkv");

        assertEquals("/storage/ABCD-1234/Movies",
                PlayerActivity.getMissingDirectoryPath(uri, file));
        assertEquals("ABCD-1234", PlayerActivity.getMissingDriveIdentifier(uri, file));
    }

    @Test
    public void nonFileUriIsKeptAsAUsefulLocationIdentifier() {
        Uri uri = Uri.parse("content://media/external/video/media/42");

        assertEquals(uri.toString(), PlayerActivity.getMissingDirectoryPath(uri, null));
        assertNull(PlayerActivity.getMissingDriveIdentifier(uri, null));
    }

    @Test
    public void internalEmulatedStorageIsNotReportedAsARemovableDrive() {
        Uri uri = Uri.fromFile(new File("/storage/emulated/0/Movies/video.mkv"));

        assertNull(PlayerActivity.getMissingDriveIdentifier(uri, null));
        assertFalse(PlayerActivity.shouldPromptForMissingLocalMedia(true, -1, uri, null));
    }

    @Test
    public void missingDrivePromptsWhenPlayerCannotReportFileExistence() {
        Uri uri = Uri.parse("/storage/NOVA-MISSING-TEST/Movies/video.mkv");

        assertTrue(PlayerActivity.shouldPromptForMissingLocalMedia(false, -1, uri, null));
    }

    @Test
    public void unavailablePlayerFileCheckStillUsesTheMissingStateForLocalItems() {
        Uri uri = Uri.parse("content://media/external/video/media/42");

        assertTrue(PlayerActivity.shouldPromptForMissingLocalMedia(true, 0, uri, null));
        assertFalse(PlayerActivity.shouldPromptForMissingLocalMedia(false, 0, uri, null));
    }
}
