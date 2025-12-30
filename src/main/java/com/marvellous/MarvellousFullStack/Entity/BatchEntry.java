package com.marvellous.MarvellousFullStack.Entity;    //POJO class ORM

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

//ORM
@Document(collection = "BatchDetails")
@Getter
@Setter
public class BatchEntry
{
   private ObjectId id;
   private String name;
   private int fees;
}
