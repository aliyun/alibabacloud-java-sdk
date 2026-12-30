// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class FindCodeResponseBody extends TeaModel {
    @NameInMap("activityCode")
    public String activityCode;

    @NameInMap("code")
    public String code;

    @NameInMap("effectiveTime")
    public String effectiveTime;

    @NameInMap("expireTime")
    public String expireTime;

    @NameInMap("id")
    public Integer id;

    @NameInMap("msg")
    public String msg;

    @NameInMap("niche")
    public Integer niche;

    @NameInMap("ownerHid")
    public Long ownerHid;

    @NameInMap("ownerId")
    public Long ownerId;

    @NameInMap("promotionCode")
    public String promotionCode;

    @NameInMap("restrictAllUser")
    public Integer restrictAllUser;

    @NameInMap("restrictSingleUser")
    public Integer restrictSingleUser;

    @NameInMap("suitableCrow")
    public Integer suitableCrow;

    public static FindCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FindCodeResponseBody self = new FindCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public FindCodeResponseBody setActivityCode(String activityCode) {
        this.activityCode = activityCode;
        return this;
    }
    public String getActivityCode() {
        return this.activityCode;
    }

    public FindCodeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FindCodeResponseBody setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    public FindCodeResponseBody setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public String getExpireTime() {
        return this.expireTime;
    }

    public FindCodeResponseBody setId(Integer id) {
        this.id = id;
        return this;
    }
    public Integer getId() {
        return this.id;
    }

    public FindCodeResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public FindCodeResponseBody setNiche(Integer niche) {
        this.niche = niche;
        return this;
    }
    public Integer getNiche() {
        return this.niche;
    }

    public FindCodeResponseBody setOwnerHid(Long ownerHid) {
        this.ownerHid = ownerHid;
        return this;
    }
    public Long getOwnerHid() {
        return this.ownerHid;
    }

    public FindCodeResponseBody setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public FindCodeResponseBody setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public FindCodeResponseBody setRestrictAllUser(Integer restrictAllUser) {
        this.restrictAllUser = restrictAllUser;
        return this;
    }
    public Integer getRestrictAllUser() {
        return this.restrictAllUser;
    }

    public FindCodeResponseBody setRestrictSingleUser(Integer restrictSingleUser) {
        this.restrictSingleUser = restrictSingleUser;
        return this;
    }
    public Integer getRestrictSingleUser() {
        return this.restrictSingleUser;
    }

    public FindCodeResponseBody setSuitableCrow(Integer suitableCrow) {
        this.suitableCrow = suitableCrow;
        return this;
    }
    public Integer getSuitableCrow() {
        return this.suitableCrow;
    }

}
