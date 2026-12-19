package com.archos.mediacenter.video.player;

import android.app.Application;
import android.net.Uri;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.io.File;

import static org.junit.Assert.assertEquals;

@RunWith(RobolectricTestRunner.class)
@Config(application = Application.class, manifest = Config.NONE, sdk = 30)
public class MissingMediaLocationTest {
    @Test
    public void fileUriShowsTheDirectoryContainingTheMissingVideo() {
        Uri uri = Uri.fromFile(new File("/storage/ABCD-1234/Movies/video.mkv"));

        assertEquals("/storage/ABCD-1234/Movies",
                PlayerActivity.getMissingDirectoryPath(uri, null));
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
    }

    @Test
    public void nonFileUriIsKeptAsAUsefulLocationIdentifier() {
        Uri uri = Uri.parse("content://media/external/video/media/42");

        assertEquals(uri.toString(), PlayerActivity.getMissingDirectoryPath(uri, null));
    }
}
