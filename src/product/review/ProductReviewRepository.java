package product.review;

import util.repository.BaseRepository;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ProductReviewRepository extends BaseRepository<ProductReview> {

    public LinkedList<ProductReview> findUserReviews(int userID) {

        LinkedList<ProductReview> userReviews = this.getStream()
                                                    .filter(review -> review.getUserID() == userID)
                                                    .collect(Collectors.toCollection(LinkedList::new));

        return userReviews.isEmpty() ? null : userReviews;
    }

    public LinkedList<ProductReview> findProductReviews(int productID) {

        LinkedList<ProductReview> productReviews = this.getStream()
                                                        .filter(review -> review.getProductID() == productID)
                                                        .collect(Collectors.toCollection(LinkedList::new));

        return productReviews.isEmpty() ? null : productReviews;
    }

    public void removeUserID(int userID) {

        LinkedList<ProductReview> userReviews =  findUserReviews(userID);

        for(ProductReview review : userReviews)
            review.setUserID(-1);
    }

    public void removeProductID(int productID) {

        this.getStream()
                .filter(review -> review.getProductID() == productID)
                .forEach(getRepository()::remove);
    }

    @Override
    public boolean isUnique(ProductReview review) {

        return this.getStream()
                    .filter(r -> r.getUserID() == review.getUserID() &&
                                                    r.getProductID() == review.getProductID())
                    .findAny()
                    .isEmpty();
    }
}
