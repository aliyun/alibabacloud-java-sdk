// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentProgressResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>处理进展列表</p>
     */
    @NameInMap("Data")
    public java.util.List<ListIncidentProgressResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListIncidentProgressResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentProgressResponseBody self = new ListIncidentProgressResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentProgressResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListIncidentProgressResponseBody setData(java.util.List<ListIncidentProgressResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListIncidentProgressResponseBodyData> getData() {
        return this.data;
    }

    public ListIncidentProgressResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIncidentProgressResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentProgressResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIncidentProgressResponseBodyDataProgressDesc extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentProgressResponseBodyDataProgressDesc build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentProgressResponseBodyDataProgressDesc self = new ListIncidentProgressResponseBodyDataProgressDesc();
            return TeaModel.build(map, self);
        }

        public ListIncidentProgressResponseBodyDataProgressDesc setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentProgressResponseBodyDataProgressDesc setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentProgressResponseBodyData extends TeaModel {
        @NameInMap("GmtCreateTimeStamp")
        public Long gmtCreateTimeStamp;

        /**
         * <p>事件单号</p>
         */
        @NameInMap("PhdVid")
        public String phdVid;

        @NameInMap("ProgressDesc")
        public ListIncidentProgressResponseBodyDataProgressDesc progressDesc;

        public static ListIncidentProgressResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentProgressResponseBodyData self = new ListIncidentProgressResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIncidentProgressResponseBodyData setGmtCreateTimeStamp(Long gmtCreateTimeStamp) {
            this.gmtCreateTimeStamp = gmtCreateTimeStamp;
            return this;
        }
        public Long getGmtCreateTimeStamp() {
            return this.gmtCreateTimeStamp;
        }

        public ListIncidentProgressResponseBodyData setPhdVid(String phdVid) {
            this.phdVid = phdVid;
            return this;
        }
        public String getPhdVid() {
            return this.phdVid;
        }

        public ListIncidentProgressResponseBodyData setProgressDesc(ListIncidentProgressResponseBodyDataProgressDesc progressDesc) {
            this.progressDesc = progressDesc;
            return this;
        }
        public ListIncidentProgressResponseBodyDataProgressDesc getProgressDesc() {
            return this.progressDesc;
        }

    }

}
