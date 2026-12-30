// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class GetPromotionClickDetailResponseBody extends TeaModel {
    @NameInMap("clickKey")
    public Integer clickKey;

    @NameInMap("clickType")
    public Integer clickType;

    @NameInMap("clickUrl")
    public String clickUrl;

    @NameInMap("code")
    public String code;

    @NameInMap("eventName")
    public String eventName;

    @NameInMap("id")
    public Integer id;

    @NameInMap("media")
    public String media;

    @NameInMap("mediaType")
    public String mediaType;

    @NameInMap("msg")
    public String msg;

    @NameInMap("niche")
    public String niche;

    public static GetPromotionClickDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPromotionClickDetailResponseBody self = new GetPromotionClickDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPromotionClickDetailResponseBody setClickKey(Integer clickKey) {
        this.clickKey = clickKey;
        return this;
    }
    public Integer getClickKey() {
        return this.clickKey;
    }

    public GetPromotionClickDetailResponseBody setClickType(Integer clickType) {
        this.clickType = clickType;
        return this;
    }
    public Integer getClickType() {
        return this.clickType;
    }

    public GetPromotionClickDetailResponseBody setClickUrl(String clickUrl) {
        this.clickUrl = clickUrl;
        return this;
    }
    public String getClickUrl() {
        return this.clickUrl;
    }

    public GetPromotionClickDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetPromotionClickDetailResponseBody setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }
    public String getEventName() {
        return this.eventName;
    }

    public GetPromotionClickDetailResponseBody setId(Integer id) {
        this.id = id;
        return this;
    }
    public Integer getId() {
        return this.id;
    }

    public GetPromotionClickDetailResponseBody setMedia(String media) {
        this.media = media;
        return this;
    }
    public String getMedia() {
        return this.media;
    }

    public GetPromotionClickDetailResponseBody setMediaType(String mediaType) {
        this.mediaType = mediaType;
        return this;
    }
    public String getMediaType() {
        return this.mediaType;
    }

    public GetPromotionClickDetailResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public GetPromotionClickDetailResponseBody setNiche(String niche) {
        this.niche = niche;
        return this;
    }
    public String getNiche() {
        return this.niche;
    }

}
