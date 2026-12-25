// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class MerchandisePlacementDetectionProResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The detection results of the Pro edition.</p>
     */
    @NameInMap("Data")
    public MerchandisePlacementDetectionProResponseBodyData data;

    /**
     * <p>The return message or failure description.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>70CBEFDF-BB17-1EB3-8A21-569F3124738F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static MerchandisePlacementDetectionProResponseBody build(java.util.Map<String, ?> map) throws Exception {
        MerchandisePlacementDetectionProResponseBody self = new MerchandisePlacementDetectionProResponseBody();
        return TeaModel.build(map, self);
    }

    public MerchandisePlacementDetectionProResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public MerchandisePlacementDetectionProResponseBody setData(MerchandisePlacementDetectionProResponseBodyData data) {
        this.data = data;
        return this;
    }
    public MerchandisePlacementDetectionProResponseBodyData getData() {
        return this.data;
    }

    public MerchandisePlacementDetectionProResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public MerchandisePlacementDetectionProResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public MerchandisePlacementDetectionProResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class MerchandisePlacementDetectionProResponseBodyDataDataTop1 extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>0.89</p>
         */
        @NameInMap("Score")
        public Double score;

        /**
         * <strong>example:</strong>
         * <p>176079</p>
         */
        @NameInMap("SkuId")
        public String skuId;

        /**
         * <strong>example:</strong>
         * <p>光明牛奶500ml</p>
         */
        @NameInMap("SkuName")
        public String skuName;

        public static MerchandisePlacementDetectionProResponseBodyDataDataTop1 build(java.util.Map<String, ?> map) throws Exception {
            MerchandisePlacementDetectionProResponseBodyDataDataTop1 self = new MerchandisePlacementDetectionProResponseBodyDataDataTop1();
            return TeaModel.build(map, self);
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTop1 setScore(Double score) {
            this.score = score;
            return this;
        }
        public Double getScore() {
            return this.score;
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTop1 setSkuId(String skuId) {
            this.skuId = skuId;
            return this;
        }
        public String getSkuId() {
            return this.skuId;
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTop1 setSkuName(String skuName) {
            this.skuName = skuName;
            return this;
        }
        public String getSkuName() {
            return this.skuName;
        }

    }

    public static class MerchandisePlacementDetectionProResponseBodyDataDataTopk extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Rank")
        public Integer rank;

        /**
         * <strong>example:</strong>
         * <p>0.82</p>
         */
        @NameInMap("Score")
        public Double score;

        /**
         * <strong>example:</strong>
         * <p>50032804</p>
         */
        @NameInMap("SkuId")
        public String skuId;

        /**
         * <strong>example:</strong>
         * <p>王饺子</p>
         */
        @NameInMap("SkuName")
        public String skuName;

        public static MerchandisePlacementDetectionProResponseBodyDataDataTopk build(java.util.Map<String, ?> map) throws Exception {
            MerchandisePlacementDetectionProResponseBodyDataDataTopk self = new MerchandisePlacementDetectionProResponseBodyDataDataTopk();
            return TeaModel.build(map, self);
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTopk setRank(Integer rank) {
            this.rank = rank;
            return this;
        }
        public Integer getRank() {
            return this.rank;
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTopk setScore(Double score) {
            this.score = score;
            return this;
        }
        public Double getScore() {
            return this.score;
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTopk setSkuId(String skuId) {
            this.skuId = skuId;
            return this;
        }
        public String getSkuId() {
            return this.skuId;
        }

        public MerchandisePlacementDetectionProResponseBodyDataDataTopk setSkuName(String skuName) {
            this.skuName = skuName;
            return this;
        }
        public String getSkuName() {
            return this.skuName;
        }

    }

    public static class MerchandisePlacementDetectionProResponseBodyDataData extends TeaModel {
        @NameInMap("Bbox")
        public java.util.List<Double> bbox;

        /**
         * <p>The index of the bounding box, starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Idx")
        public Integer idx;

        /**
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("Top1")
        public MerchandisePlacementDetectionProResponseBodyDataDataTop1 top1;

        @NameInMap("Topk")
        public java.util.List<MerchandisePlacementDetectionProResponseBodyDataDataTopk> topk;

        public static MerchandisePlacementDetectionProResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            MerchandisePlacementDetectionProResponseBodyDataData self = new MerchandisePlacementDetectionProResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public MerchandisePlacementDetectionProResponseBodyDataData setBbox(java.util.List<Double> bbox) {
            this.bbox = bbox;
            return this;
        }
        public java.util.List<Double> getBbox() {
            return this.bbox;
        }

        public MerchandisePlacementDetectionProResponseBodyDataData setIdx(Integer idx) {
            this.idx = idx;
            return this;
        }
        public Integer getIdx() {
            return this.idx;
        }

        public MerchandisePlacementDetectionProResponseBodyDataData setTop1(MerchandisePlacementDetectionProResponseBodyDataDataTop1 top1) {
            this.top1 = top1;
            return this;
        }
        public MerchandisePlacementDetectionProResponseBodyDataDataTop1 getTop1() {
            return this.top1;
        }

        public MerchandisePlacementDetectionProResponseBodyDataData setTopk(java.util.List<MerchandisePlacementDetectionProResponseBodyDataDataTopk> topk) {
            this.topk = topk;
            return this;
        }
        public java.util.List<MerchandisePlacementDetectionProResponseBodyDataDataTopk> getTopk() {
            return this.topk;
        }

    }

    public static class MerchandisePlacementDetectionProResponseBodyData extends TeaModel {
        /**
         * <p>The number of valid bounding boxes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("BoxCount")
        public Integer boxCount;

        /**
         * <p>The list of detection details for each bounding box.</p>
         */
        @NameInMap("Data")
        public java.util.List<MerchandisePlacementDetectionProResponseBodyDataData> data;

        /**
         * <p>The usage information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProcessingCount&quot;:1}</p>
         */
        @NameInMap("UsageMap")
        public java.util.Map<String, Long> usageMap;

        public static MerchandisePlacementDetectionProResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            MerchandisePlacementDetectionProResponseBodyData self = new MerchandisePlacementDetectionProResponseBodyData();
            return TeaModel.build(map, self);
        }

        public MerchandisePlacementDetectionProResponseBodyData setBoxCount(Integer boxCount) {
            this.boxCount = boxCount;
            return this;
        }
        public Integer getBoxCount() {
            return this.boxCount;
        }

        public MerchandisePlacementDetectionProResponseBodyData setData(java.util.List<MerchandisePlacementDetectionProResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<MerchandisePlacementDetectionProResponseBodyDataData> getData() {
            return this.data;
        }

        public MerchandisePlacementDetectionProResponseBodyData setUsageMap(java.util.Map<String, Long> usageMap) {
            this.usageMap = usageMap;
            return this;
        }
        public java.util.Map<String, Long> getUsageMap() {
            return this.usageMap;
        }

    }

}
