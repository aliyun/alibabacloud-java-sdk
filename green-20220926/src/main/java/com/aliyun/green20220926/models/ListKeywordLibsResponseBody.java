// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926.models;

import com.aliyun.tea.*;

public class ListKeywordLibsResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListKeywordLibsResponseBodyData> data;

    /**
     * <p>The detailed description of the error code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The ID assigned by the backend to uniquely identify the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListKeywordLibsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListKeywordLibsResponseBody self = new ListKeywordLibsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListKeywordLibsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListKeywordLibsResponseBody setData(java.util.List<ListKeywordLibsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListKeywordLibsResponseBodyData> getData() {
        return this.data;
    }

    public ListKeywordLibsResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public ListKeywordLibsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListKeywordLibsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListKeywordLibsResponseBodyData extends TeaModel {
        /**
         * <p>Specifies whether to enable the distance limit for combined words.</p>
         */
        @NameInMap("DistanceEnabled")
        public Boolean distanceEnabled;

        /**
         * <p>The distance between combined words, which is the maximum number of characters allowed between keywords in a combined word (&amp;). Valid values: 1 to 20000. If the distance limit is enabled but not explicitly set, the default value is 20. If the distance limit is disabled, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("DistanceValue")
        public Integer distanceValue;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-11-30 16:30:29</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The number of keywords.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("KeywordCount")
        public String keywordCount;

        /**
         * <p>The library ID.</p>
         * 
         * <strong>example:</strong>
         * <p>custom_xxxxx</p>
         */
        @NameInMap("LibId")
        public String libId;

        /**
         * <p>The library name.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("LibName")
        public String libName;

        /**
         * <p>The match mode. A value of sentence indicates an exact match, where a hit occurs only when the text exactly matches the keyword. A value of contain indicates a partial match, where a hit occurs when the text contains the keyword. Default value: contain.</p>
         * 
         * <strong>example:</strong>
         * <p>contain</p>
         */
        @NameInMap("MatchMode")
        public String matchMode;

        /**
         * <p>The library preprocessing list. If ServiceCode is not specified or not configured, an empty array is returned.</p>
         */
        @NameInMap("PreprocessList")
        public java.util.List<String> preprocessList;

        /**
         * <p>The associated services.</p>
         * 
         * <strong>example:</strong>
         * <p>service1,service2</p>
         */
        @NameInMap("ServiceCodes")
        public String serviceCodes;

        /**
         * <p>The Alibaba Cloud account UID.</p>
         * 
         * <strong>example:</strong>
         * <p>19964*****086772</p>
         */
        @NameInMap("Uid")
        public String uid;

        public static ListKeywordLibsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListKeywordLibsResponseBodyData self = new ListKeywordLibsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListKeywordLibsResponseBodyData setDistanceEnabled(Boolean distanceEnabled) {
            this.distanceEnabled = distanceEnabled;
            return this;
        }
        public Boolean getDistanceEnabled() {
            return this.distanceEnabled;
        }

        public ListKeywordLibsResponseBodyData setDistanceValue(Integer distanceValue) {
            this.distanceValue = distanceValue;
            return this;
        }
        public Integer getDistanceValue() {
            return this.distanceValue;
        }

        public ListKeywordLibsResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListKeywordLibsResponseBodyData setKeywordCount(String keywordCount) {
            this.keywordCount = keywordCount;
            return this;
        }
        public String getKeywordCount() {
            return this.keywordCount;
        }

        public ListKeywordLibsResponseBodyData setLibId(String libId) {
            this.libId = libId;
            return this;
        }
        public String getLibId() {
            return this.libId;
        }

        public ListKeywordLibsResponseBodyData setLibName(String libName) {
            this.libName = libName;
            return this;
        }
        public String getLibName() {
            return this.libName;
        }

        public ListKeywordLibsResponseBodyData setMatchMode(String matchMode) {
            this.matchMode = matchMode;
            return this;
        }
        public String getMatchMode() {
            return this.matchMode;
        }

        public ListKeywordLibsResponseBodyData setPreprocessList(java.util.List<String> preprocessList) {
            this.preprocessList = preprocessList;
            return this;
        }
        public java.util.List<String> getPreprocessList() {
            return this.preprocessList;
        }

        public ListKeywordLibsResponseBodyData setServiceCodes(String serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public String getServiceCodes() {
            return this.serviceCodes;
        }

        public ListKeywordLibsResponseBodyData setUid(String uid) {
            this.uid = uid;
            return this;
        }
        public String getUid() {
            return this.uid;
        }

    }

}
