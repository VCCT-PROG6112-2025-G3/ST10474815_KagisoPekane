
package tvseriesapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class SeriesTest {

  
    private Series seedApp() {
        Series app = new Series();
        app.addSeries(new SeriesModel("101", "Extreme Sports", "12", "10"));
        return app;
    }

    @Test
    public void TestSearchSeries() {
        Series app = seedApp();
        SeriesModel s = app.searchById("101");
        assertNotNull("Series should be found", s);
        assertEquals("101", s.SeriesId);
        assertEquals("Extreme Sports", s.SeriesName);
        assertEquals("12", s.SeriesAge);
        assertEquals("10", s.SeriesNumberOfEpisodes);
    }

    
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        Series app = seedApp();
        SeriesModel s = app.searchById("999");
        assertNull("Series should NOT be found", s);
    }

    @Test
    public void TestUpdateSeries() {
        Series app = seedApp();
        boolean updated = app.updateSeries("101", "Extreme Sports 2025", "10", "12");
        assertTrue("Update should succeed", updated);

        SeriesModel s = app.searchById("101");
        assertNotNull(s);
        assertEquals("Extreme Sports 2025", s.SeriesName);
        assertEquals("10", s.SeriesAge);
        assertEquals("12", s.SeriesNumberOfEpisodes);
    }

 
    @Test
    public void TestDeleteSeries() {
        Series app = seedApp();
        boolean deleted = app.deleteSeriesById("101");
        assertTrue("Delete should succeed", deleted);
        assertNull("Deleted series should not be found", app.searchById("101"));
    }

   
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        Series app = seedApp();
        boolean deleted = app.deleteSeriesById("999");
        assertFalse("Delete should fail for unknown id", deleted);
        assertNotNull("Original series must remain", app.searchById("101"));
    }

 
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        Series app = new Series();
        assertTrue(app.isValidAge("2"));   
        assertTrue(app.isValidAge("12")); 
        assertTrue(app.isValidAge("18"));
    }

   
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        Series app = new Series();
        assertFalse(app.isValidAge("Ten")); 
        assertFalse(app.isValidAge("1"));   
        assertFalse(app.isValidAge("32"));  
        assertFalse(app.isValidAge(""));    
        assertFalse(app.isValidAge(null));  
    }
}