// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class FindLatestUserCodeResponseBody extends TeaModel {
    @NameInMap("code")
    public String code;

    @NameInMap("data")
    public FindLatestUserCodeResponseBodyData data;

    @NameInMap("msg")
    public String msg;

    public static FindLatestUserCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FindLatestUserCodeResponseBody self = new FindLatestUserCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public FindLatestUserCodeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FindLatestUserCodeResponseBody setData(FindLatestUserCodeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public FindLatestUserCodeResponseBodyData getData() {
        return this.data;
    }

    public FindLatestUserCodeResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public static class FindLatestUserCodeResponseBodyDataPromotionCode extends TeaModel {
        @NameInMap("activityCode")
        public String activityCode;

        @NameInMap("effectiveTime")
        public String effectiveTime;

        @NameInMap("expireTime")
        public String expireTime;

        @NameInMap("id")
        public Integer id;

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

        public static FindLatestUserCodeResponseBodyDataPromotionCode build(java.util.Map<String, ?> map) throws Exception {
            FindLatestUserCodeResponseBodyDataPromotionCode self = new FindLatestUserCodeResponseBodyDataPromotionCode();
            return TeaModel.build(map, self);
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setActivityCode(String activityCode) {
            this.activityCode = activityCode;
            return this;
        }
        public String getActivityCode() {
            return this.activityCode;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setEffectiveTime(String effectiveTime) {
            this.effectiveTime = effectiveTime;
            return this;
        }
        public String getEffectiveTime() {
            return this.effectiveTime;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setId(Integer id) {
            this.id = id;
            return this;
        }
        public Integer getId() {
            return this.id;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setNiche(Integer niche) {
            this.niche = niche;
            return this;
        }
        public Integer getNiche() {
            return this.niche;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setOwnerHid(Long ownerHid) {
            this.ownerHid = ownerHid;
            return this;
        }
        public Long getOwnerHid() {
            return this.ownerHid;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setOwnerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }
        public Long getOwnerId() {
            return this.ownerId;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setPromotionCode(String promotionCode) {
            this.promotionCode = promotionCode;
            return this;
        }
        public String getPromotionCode() {
            return this.promotionCode;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setRestrictAllUser(Integer restrictAllUser) {
            this.restrictAllUser = restrictAllUser;
            return this;
        }
        public Integer getRestrictAllUser() {
            return this.restrictAllUser;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setRestrictSingleUser(Integer restrictSingleUser) {
            this.restrictSingleUser = restrictSingleUser;
            return this;
        }
        public Integer getRestrictSingleUser() {
            return this.restrictSingleUser;
        }

        public FindLatestUserCodeResponseBodyDataPromotionCode setSuitableCrow(Integer suitableCrow) {
            this.suitableCrow = suitableCrow;
            return this;
        }
        public Integer getSuitableCrow() {
            return this.suitableCrow;
        }

    }

    public static class FindLatestUserCodeResponseBodyData extends TeaModel {
        @NameInMap("PromotionCode")
        public java.util.List<FindLatestUserCodeResponseBodyDataPromotionCode> promotionCode;

        public static FindLatestUserCodeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            FindLatestUserCodeResponseBodyData self = new FindLatestUserCodeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public FindLatestUserCodeResponseBodyData setPromotionCode(java.util.List<FindLatestUserCodeResponseBodyDataPromotionCode> promotionCode) {
            this.promotionCode = promotionCode;
            return this;
        }
        public java.util.List<FindLatestUserCodeResponseBodyDataPromotionCode> getPromotionCode() {
            return this.promotionCode;
        }

    }

}
