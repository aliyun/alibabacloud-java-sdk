// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasEcsAttachMsgResponseBody extends TeaModel {
    /**
     * <p>The list of RASP onboarding details for the ECS asset.</p>
     */
    @NameInMap("EcsAttachMsgList")
    public java.util.List<DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList> ecsAttachMsgList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of onboarding detail records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>289</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeSasEcsAttachMsgResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasEcsAttachMsgResponseBody self = new DescribeSasEcsAttachMsgResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasEcsAttachMsgResponseBody setEcsAttachMsgList(java.util.List<DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList> ecsAttachMsgList) {
        this.ecsAttachMsgList = ecsAttachMsgList;
        return this;
    }
    public java.util.List<DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList> getEcsAttachMsgList() {
        return this.ecsAttachMsgList;
    }

    public DescribeSasEcsAttachMsgResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSasEcsAttachMsgResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList extends TeaModel {
        /**
         * <p>The RASP accessed state. Valid values:</p>
         * <ul>
         * <li>0: Success.</li>
         * <li>-1: Dynamic injection exception.</li>
         * <li>-2: No RASP instance exists for the corresponding PID.</li>
         * <li>-11: Dynamic installation timeout.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AttachState")
        public Integer attachState;

        /**
         * <p>The RASP onboarding time. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1711555200</p>
         */
        @NameInMap("AttachTime")
        public Long attachTime;

        /**
         * <p>The command line used to start the process.</p>
         * 
         * <strong>example:</strong>
         * <p>java -jar app.jar</p>
         */
        @NameInMap("CmdLine")
        public String cmdLine;

        /**
         * <p>The exception information during the RASP onboarding process.</p>
         * 
         * <strong>example:</strong>
         * <p>Manually onboarded</p>
         */
        @NameInMap("ErrorMsg")
        public String errorMsg;

        /**
         * <p>The process ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("Pid")
        public Integer pid;

        /**
         * <p>The raw onboarding information reported by the probe in text format.</p>
         * 
         * <strong>example:</strong>
         * <p>attach success</p>
         */
        @NameInMap("RawMessage")
        public String rawMessage;

        public static DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList self = new DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList();
            return TeaModel.build(map, self);
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setAttachState(Integer attachState) {
            this.attachState = attachState;
            return this;
        }
        public Integer getAttachState() {
            return this.attachState;
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setAttachTime(Long attachTime) {
            this.attachTime = attachTime;
            return this;
        }
        public Long getAttachTime() {
            return this.attachTime;
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setCmdLine(String cmdLine) {
            this.cmdLine = cmdLine;
            return this;
        }
        public String getCmdLine() {
            return this.cmdLine;
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setPid(Integer pid) {
            this.pid = pid;
            return this;
        }
        public Integer getPid() {
            return this.pid;
        }

        public DescribeSasEcsAttachMsgResponseBodyEcsAttachMsgList setRawMessage(String rawMessage) {
            this.rawMessage = rawMessage;
            return this;
        }
        public String getRawMessage() {
            return this.rawMessage;
        }

    }

}
