/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Set;
import java.util.List;

import org.junit.Test;


public class ExtractTest {

    /*
     * TODO: your testing strategies for these methods should go here.
     * See the ic03-testing exercise for examples of what a testing strategy comment looks like.
     * Make sure you have partitions.
     */
    
    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    
    private static final Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
    private static final Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testGetTimespanTwoTweets() {
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d2, timespan.getEnd());
    }
    
    @Test
    public void testGetMentionedUsersNoMention() {
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet1));
        
        assertTrue("expected empty set", mentionedUsers.isEmpty());
    }
    
    /**
     * Testing strategy for getTimespan():
     *  - tweets.size() = 1 → start == end
     *  - tweets.size() > 1 → start = earliest tweet, end = latest tweet
     *  - tweets in arbitrary order
     *  - tweets with same timestamp
     * 
     * Testing strategy for getMentionedUsers():
     *  - no mentions
     *  - one mention
     *  - multiple mentions
     *  - duplicate mentions (case-insensitive)
     *  - mention at start, middle, end
     *  - invalid mentions (e.g. email addresses)
     */


    @Test
    public void testGetTimespanSingleTweet() {
        Instant time = Instant.parse("2025-10-06T10:00:00Z");
        Tweet tweet = new Tweet(1, "user", "Hello world", time);
        Timespan span = Extract.getTimespan(List.of(tweet));
        assertEquals(time, span.getStart());
        assertEquals(time, span.getEnd());
    }

    @Test
    public void testGetMentionedUsersMultipleCases() {
        Tweet tweet1 = new Tweet(1, "a", "Hi @John and @mary", Instant.now());
        Tweet tweet2 = new Tweet(2, "b", "Hey @john!", Instant.now());
        Set<String> users = Extract.getMentionedUsers(List.of(tweet1, tweet2));
        assertTrue(users.contains("john"));
        assertTrue(users.contains("mary"));
        assertEquals(2, users.size());
    }

    /*
     * Warning: all the tests you write here must be runnable against any
     * Extract class that follows the spec. It will be run against several staff
     * implementations of Extract, which will be done by overwriting
     * (temporarily) your version of Extract with the staff's version.
     * DO NOT strengthen the spec of Extract or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in Extract, because that means you're testing a
     * stronger spec than Extract says. If you need such helper methods, define
     * them in a different class. If you only need them in this test class, then
     * keep them in this test class.
     */

}
