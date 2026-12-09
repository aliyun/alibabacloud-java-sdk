// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeRecoverableOtsInstancesResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. A value of successful indicates success, and an error message is returned when an error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The list of recoverable Tablestore instances and tables.</p>
     */
    @NameInMap("OtsInstances")
    public java.util.List<DescribeRecoverableOtsInstancesResponseBodyOtsInstances> otsInstances;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>14DC089E-5DD3-5028-AEDB-93D78E11DB2A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeRecoverableOtsInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRecoverableOtsInstancesResponseBody self = new DescribeRecoverableOtsInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRecoverableOtsInstancesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeRecoverableOtsInstancesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeRecoverableOtsInstancesResponseBody setOtsInstances(java.util.List<DescribeRecoverableOtsInstancesResponseBodyOtsInstances> otsInstances) {
        this.otsInstances = otsInstances;
        return this;
    }
    public java.util.List<DescribeRecoverableOtsInstancesResponseBodyOtsInstances> getOtsInstances() {
        return this.otsInstances;
    }

    public DescribeRecoverableOtsInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeRecoverableOtsInstancesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeRecoverableOtsInstancesResponseBodyOtsInstances extends TeaModel {
        /**
         * <p>The name of the recoverable Tablestore instance.</p>
         * 
         * <strong>example:</strong>
         * <p>instancename</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The list of recoverable Tablestore tables.</p>
         */
        @NameInMap("TableNames")
        public java.util.List<String> tableNames;

        public static DescribeRecoverableOtsInstancesResponseBodyOtsInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeRecoverableOtsInstancesResponseBodyOtsInstances self = new DescribeRecoverableOtsInstancesResponseBodyOtsInstances();
            return TeaModel.build(map, self);
        }

        public DescribeRecoverableOtsInstancesResponseBodyOtsInstances setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public DescribeRecoverableOtsInstancesResponseBodyOtsInstances setTableNames(java.util.List<String> tableNames) {
            this.tableNames = tableNames;
            return this;
        }
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

    }

}
