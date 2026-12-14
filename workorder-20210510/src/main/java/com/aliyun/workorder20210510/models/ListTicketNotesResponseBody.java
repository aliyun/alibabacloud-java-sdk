// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20210510.models;

import com.aliyun.tea.*;

public class ListTicketNotesResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    @NameInMap("Data")
    public java.util.List<ListTicketNotesResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListTicketNotesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTicketNotesResponseBody self = new ListTicketNotesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTicketNotesResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListTicketNotesResponseBody setData(java.util.List<ListTicketNotesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListTicketNotesResponseBodyData> getData() {
        return this.data;
    }

    public ListTicketNotesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListTicketNotesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTicketNotesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListTicketNotesResponseBodyDataDataInfo extends TeaModel {
        @NameInMap("Content")
        public String content;

        @NameInMap("Schema")
        public String schema;

        public static ListTicketNotesResponseBodyDataDataInfo build(java.util.Map<String, ?> map) throws Exception {
            ListTicketNotesResponseBodyDataDataInfo self = new ListTicketNotesResponseBodyDataDataInfo();
            return TeaModel.build(map, self);
        }

        public ListTicketNotesResponseBodyDataDataInfo setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListTicketNotesResponseBodyDataDataInfo setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

    }

    public static class ListTicketNotesResponseBodyDataUserInfo extends TeaModel {
        @NameInMap("Role")
        public Integer role;

        @NameInMap("UserName")
        public String userName;

        public static ListTicketNotesResponseBodyDataUserInfo build(java.util.Map<String, ?> map) throws Exception {
            ListTicketNotesResponseBodyDataUserInfo self = new ListTicketNotesResponseBodyDataUserInfo();
            return TeaModel.build(map, self);
        }

        public ListTicketNotesResponseBodyDataUserInfo setRole(Integer role) {
            this.role = role;
            return this;
        }
        public Integer getRole() {
            return this.role;
        }

        public ListTicketNotesResponseBodyDataUserInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class ListTicketNotesResponseBodyData extends TeaModel {
        @NameInMap("CreateTime")
        public Long createTime;

        @NameInMap("DataInfo")
        public ListTicketNotesResponseBodyDataDataInfo dataInfo;

        @NameInMap("DialogId")
        public Long dialogId;

        @NameInMap("Status")
        public Integer status;

        @NameInMap("Tip")
        public String tip;

        @NameInMap("Type")
        public Integer type;

        @NameInMap("UserInfo")
        public ListTicketNotesResponseBodyDataUserInfo userInfo;

        public static ListTicketNotesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTicketNotesResponseBodyData self = new ListTicketNotesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTicketNotesResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListTicketNotesResponseBodyData setDataInfo(ListTicketNotesResponseBodyDataDataInfo dataInfo) {
            this.dataInfo = dataInfo;
            return this;
        }
        public ListTicketNotesResponseBodyDataDataInfo getDataInfo() {
            return this.dataInfo;
        }

        public ListTicketNotesResponseBodyData setDialogId(Long dialogId) {
            this.dialogId = dialogId;
            return this;
        }
        public Long getDialogId() {
            return this.dialogId;
        }

        public ListTicketNotesResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListTicketNotesResponseBodyData setTip(String tip) {
            this.tip = tip;
            return this;
        }
        public String getTip() {
            return this.tip;
        }

        public ListTicketNotesResponseBodyData setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

        public ListTicketNotesResponseBodyData setUserInfo(ListTicketNotesResponseBodyDataUserInfo userInfo) {
            this.userInfo = userInfo;
            return this;
        }
        public ListTicketNotesResponseBodyDataUserInfo getUserInfo() {
            return this.userInfo;
        }

    }

}
