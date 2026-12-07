// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class DescribeTopKeysResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public DescribeTopKeysResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>Successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>A1B2C3D4-5678-9012-3456-7890ABCDEF12</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static DescribeTopKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeTopKeysResponseBody self = new DescribeTopKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeTopKeysResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeTopKeysResponseBody setData(DescribeTopKeysResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeTopKeysResponseBodyData getData() {
        return this.data;
    }

    public DescribeTopKeysResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeTopKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeTopKeysResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class DescribeTopKeysResponseBodyDataList extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("BlocksRead")
        public Long blocksRead;

        /**
         * <strong>example:</strong>
         * <p>192.0.2.10:52341</p>
         */
        @NameInMap("ClientAddress")
        public String clientAddress;

        /**
         * <strong>example:</strong>
         * <p>2.7.0</p>
         */
        @NameInMap("ClientVersion")
        public String clientVersion;

        /**
         * <strong>example:</strong>
         * <p>2026-12-06T10:13:20Z</p>
         */
        @NameInMap("ExecuteTime")
        public String executeTime;

        /**
         * <strong>example:</strong>
         * <p>Get</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <strong>example:</strong>
         * <p>GET</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <strong>example:</strong>
         * <p>1796552000000</p>
         */
        @NameInMap("OriginTime")
        public Long originTime;

        /**
         * <strong>example:</strong>
         * <p>userId,1001</p>
         */
        @NameInMap("PrimaryKeys")
        public String primaryKeys;

        /**
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("Qps")
        public Double qps;

        /**
         * <strong>example:</strong>
         * <p>Get {&quot;row&quot;:&quot;user:1001&quot;}</p>
         */
        @NameInMap("Request")
        public String request;

        /**
         * <strong>example:</strong>
         * <p>user:1001</p>
         */
        @NameInMap("RowKey")
        public String rowKey;

        /**
         * <strong>example:</strong>
         * <p>3.2</p>
         */
        @NameInMap("Rt")
        public Double rt;

        /**
         * <strong>example:</strong>
         * <p>default.users</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <strong>example:</strong>
         * <p>64.0</p>
         */
        @NameInMap("Throughput")
        public Double throughput;

        public static DescribeTopKeysResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            DescribeTopKeysResponseBodyDataList self = new DescribeTopKeysResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public DescribeTopKeysResponseBodyDataList setBlocksRead(Long blocksRead) {
            this.blocksRead = blocksRead;
            return this;
        }
        public Long getBlocksRead() {
            return this.blocksRead;
        }

        public DescribeTopKeysResponseBodyDataList setClientAddress(String clientAddress) {
            this.clientAddress = clientAddress;
            return this;
        }
        public String getClientAddress() {
            return this.clientAddress;
        }

        public DescribeTopKeysResponseBodyDataList setClientVersion(String clientVersion) {
            this.clientVersion = clientVersion;
            return this;
        }
        public String getClientVersion() {
            return this.clientVersion;
        }

        public DescribeTopKeysResponseBodyDataList setExecuteTime(String executeTime) {
            this.executeTime = executeTime;
            return this;
        }
        public String getExecuteTime() {
            return this.executeTime;
        }

        public DescribeTopKeysResponseBodyDataList setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public DescribeTopKeysResponseBodyDataList setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public DescribeTopKeysResponseBodyDataList setOriginTime(Long originTime) {
            this.originTime = originTime;
            return this;
        }
        public Long getOriginTime() {
            return this.originTime;
        }

        public DescribeTopKeysResponseBodyDataList setPrimaryKeys(String primaryKeys) {
            this.primaryKeys = primaryKeys;
            return this;
        }
        public String getPrimaryKeys() {
            return this.primaryKeys;
        }

        public DescribeTopKeysResponseBodyDataList setQps(Double qps) {
            this.qps = qps;
            return this;
        }
        public Double getQps() {
            return this.qps;
        }

        public DescribeTopKeysResponseBodyDataList setRequest(String request) {
            this.request = request;
            return this;
        }
        public String getRequest() {
            return this.request;
        }

        public DescribeTopKeysResponseBodyDataList setRowKey(String rowKey) {
            this.rowKey = rowKey;
            return this;
        }
        public String getRowKey() {
            return this.rowKey;
        }

        public DescribeTopKeysResponseBodyDataList setRt(Double rt) {
            this.rt = rt;
            return this;
        }
        public Double getRt() {
            return this.rt;
        }

        public DescribeTopKeysResponseBodyDataList setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public DescribeTopKeysResponseBodyDataList setThroughput(Double throughput) {
            this.throughput = throughput;
            return this;
        }
        public Double getThroughput() {
            return this.throughput;
        }

    }

    public static class DescribeTopKeysResponseBodyData extends TeaModel {
        @NameInMap("List")
        public java.util.List<DescribeTopKeysResponseBodyDataList> list;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Integer pageNo;

        /**
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static DescribeTopKeysResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeTopKeysResponseBodyData self = new DescribeTopKeysResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeTopKeysResponseBodyData setList(java.util.List<DescribeTopKeysResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<DescribeTopKeysResponseBodyDataList> getList() {
            return this.list;
        }

        public DescribeTopKeysResponseBodyData setPageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Integer getPageNo() {
            return this.pageNo;
        }

        public DescribeTopKeysResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeTopKeysResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
