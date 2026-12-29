// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class GetIncidentResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>事件基础信息</p>
     */
    @NameInMap("Data")
    public GetIncidentResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static GetIncidentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIncidentResponseBody self = new GetIncidentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIncidentResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public GetIncidentResponseBody setData(GetIncidentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetIncidentResponseBodyData getData() {
        return this.data;
    }

    public GetIncidentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetIncidentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetIncidentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetIncidentResponseBodyDataTitle extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static GetIncidentResponseBodyDataTitle build(java.util.Map<String, ?> map) throws Exception {
            GetIncidentResponseBodyDataTitle self = new GetIncidentResponseBodyDataTitle();
            return TeaModel.build(map, self);
        }

        public GetIncidentResponseBodyDataTitle setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public GetIncidentResponseBodyDataTitle setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class GetIncidentResponseBodyData extends TeaModel {
        @NameInMap("EndTimeStamp")
        public Long endTimeStamp;

        @NameInMap("LastUpdateTimeStamp")
        public Long lastUpdateTimeStamp;

        /**
         * <p>事件类型，service_failure为服务异常</p>
         */
        @NameInMap("PhdType")
        public String phdType;

        @NameInMap("StartTimeStamp")
        public Long startTimeStamp;

        /**
         * <p>状态，1处理中，2已完成</p>
         */
        @NameInMap("Status")
        public Integer status;

        @NameInMap("Title")
        public GetIncidentResponseBodyDataTitle title;

        /**
         * <p>事件单号</p>
         */
        @NameInMap("Vid")
        public String vid;

        public static GetIncidentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetIncidentResponseBodyData self = new GetIncidentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetIncidentResponseBodyData setEndTimeStamp(Long endTimeStamp) {
            this.endTimeStamp = endTimeStamp;
            return this;
        }
        public Long getEndTimeStamp() {
            return this.endTimeStamp;
        }

        public GetIncidentResponseBodyData setLastUpdateTimeStamp(Long lastUpdateTimeStamp) {
            this.lastUpdateTimeStamp = lastUpdateTimeStamp;
            return this;
        }
        public Long getLastUpdateTimeStamp() {
            return this.lastUpdateTimeStamp;
        }

        public GetIncidentResponseBodyData setPhdType(String phdType) {
            this.phdType = phdType;
            return this;
        }
        public String getPhdType() {
            return this.phdType;
        }

        public GetIncidentResponseBodyData setStartTimeStamp(Long startTimeStamp) {
            this.startTimeStamp = startTimeStamp;
            return this;
        }
        public Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        public GetIncidentResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetIncidentResponseBodyData setTitle(GetIncidentResponseBodyDataTitle title) {
            this.title = title;
            return this;
        }
        public GetIncidentResponseBodyDataTitle getTitle() {
            return this.title;
        }

        public GetIncidentResponseBodyData setVid(String vid) {
            this.vid = vid;
            return this;
        }
        public String getVid() {
            return this.vid;
        }

    }

}
