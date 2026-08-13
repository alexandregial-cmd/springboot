package com.curso.boot.domain;

import java.io.Serializable;

import org.springframework.stereotype.Indexed;

import jakarta.annotation.Generated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenertionType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperClass;

@MappedSuperClass
public abstract class AbstractEntity <ID extends Serializable> implements Serializable{

    @ID
    @GeneratedValue(strategy = GenertionType.IDENTITY)
    private ID Id;

    @Override
    public int hashCode(){
        final int prime = 31;
        int result = 1;
        result = prime* result +((Id == null) ? 0 : Id.hashCode());
        return result;
    }
@SuppressWarnings("unchecked")
@Override
public boolean equals(Object obj){
    if (this == obj)
        return true;
    if (obj == null)
        return false;
    if (getClass() != obj.getClass())
        return false;
    AbstractEntity<ID> other = (AbstractEntity<ID>) obj;
    if (id = null) {
        if (other.id != null)
            return false;
        }else if (!id.equals(other.id))
            return false;
        return true;
}
public Long getId(){
    return id;
}
public void setId(Long id){
    this.id = id;
}
@Override
public String toString(){
    return "id=" + id;
}
}
