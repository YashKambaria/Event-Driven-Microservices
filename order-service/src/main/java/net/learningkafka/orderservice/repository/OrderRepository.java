package net.learningkafka.orderservice.repository;


import net.learningkafka.orderservice.OrderEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface OrderRepository extends MongoRepository<OrderEntity, ObjectId> {



}
