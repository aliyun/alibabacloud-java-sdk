// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBulkRoomListResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaBulkRoomListResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>CityCodeRequired</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>城市编码不能为空</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <strong>example:</strong>
     * <p>260E4F99-983D-1919-834C-5C42E98E5B2B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    @NameInMap("TracerId")
    public String tracerId;

    public static TravelokaBulkRoomListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBulkRoomListResponseBody self = new TravelokaBulkRoomListResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaBulkRoomListResponseBody setData(TravelokaBulkRoomListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaBulkRoomListResponseBodyData getData() {
        return this.data;
    }

    public TravelokaBulkRoomListResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaBulkRoomListResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaBulkRoomListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaBulkRoomListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaBulkRoomListResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaBulkRoomListResponseBodyData extends TeaModel {
        @NameInMap("results")
        public java.util.Map<String, java.util.List<DataResultsValue>> results;

        public static TravelokaBulkRoomListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBulkRoomListResponseBodyData self = new TravelokaBulkRoomListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaBulkRoomListResponseBodyData setResults(java.util.Map<String, java.util.List<DataResultsValue>> results) {
            this.results = results;
            return this;
        }
        public java.util.Map<String, java.util.List<DataResultsValue>> getResults() {
            return this.results;
        }

    }

}
