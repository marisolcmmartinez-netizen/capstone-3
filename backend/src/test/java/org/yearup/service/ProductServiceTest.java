package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

// lets us use fake(mock) objects in this test
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    // a fake repository, so the test never touches the real database
    @Mock
    private ProductRepository mockRepository;

    // the real service we are testing , with the fake repository put inside it
    @InjectMocks
    private ProductService serviceToTest;

    // Bug 1 - search should  also return products that are not featured
    @Test
    void search_shouldReturnProductsThatAreNotFeatured()
    {
        // ARRANGE - make one featured product and one that is not
        Product featuredHoodie = new Product();
        featuredHoodie.setFeatured(true);

        Product regularSandals = new Product();
        regularSandals.setFeatured(false);

        // the fake repository will give back these two products
        when(mockRepository.findAll()).thenReturn(Arrays.asList(featuredHoodie, regularSandals));

        // ACT - search with no options picked
        List<Product> searchResults = serviceToTest.search(null, null, null, null);

        // ASSERT - both products should come back

        assertEquals(2, searchResults.size());
        assertTrue(searchResults.contains(regularSandals));
    }





}