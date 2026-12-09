package com.liskovsoft.smartyoutubetv2.common.app.models.data;

import android.util.Log;

import java.util.HashSet;
import java.util.Set;

/**
 * Reports the channel of every video that reaches a row, once per video per process.
 * First slice of the "remote blocklist" work: a remote list can only match videos whose
 * channelId is known, so this shows which rows carry it. Logcat tag: DeslopSeen.
 */
final class SeenChannels {
    private static final String TAG = "DeslopSeen";
    private static final Set<String> sSeen = new HashSet<>();

    private SeenChannels() {
    }

    static synchronized void report(VideoGroup group, Video video) {
        if (video == null || video.videoId == null || video.isChapter || !sSeen.add(video.videoId)) {
            return;
        }

        BrowseSection section = group.getSection();
        String sectionTitle = section != null ? section.getTitle() : null;

        Log.i(TAG, String.format("section=%s row=%s shorts=%s id=%s author=%s video=%s",
                sectionTitle, group.getTitle(), video.isShorts,
                video.channelId != null && !video.channelId.isEmpty() ? video.channelId : "-",
                video.getAuthor(), video.videoId));
    }
}
