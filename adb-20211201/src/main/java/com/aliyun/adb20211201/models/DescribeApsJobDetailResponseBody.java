// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class DescribeApsJobDetailResponseBody extends TeaModel {
    /**
     * <p>The job details.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;SourceEndpointRegion&quot;:&quot;cn-beijing&quot;,&quot;DestinationEndpointRegion&quot;:&quot;cn-beijing&quot;,&quot;Status&quot;:&quot;Running&quot;,&quot;TargetTableMode&quot;:&quot;0&quot;}</p>
     */
    @NameInMap("APSJobDetail")
    public DescribeApsJobDetailResponseBodyAPSJobDetail APSJobDetail;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>-E606-4A42-BF6D-</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeApsJobDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeApsJobDetailResponseBody self = new DescribeApsJobDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeApsJobDetailResponseBody setAPSJobDetail(DescribeApsJobDetailResponseBodyAPSJobDetail APSJobDetail) {
        this.APSJobDetail = APSJobDetail;
        return this;
    }
    public DescribeApsJobDetailResponseBodyAPSJobDetail getAPSJobDetail() {
        return this.APSJobDetail;
    }

    public DescribeApsJobDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeApsJobDetailResponseBodyAPSJobDetail extends TeaModel {
        /**
         * <p>The list of synchronization objects.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("DbList")
        public String dbList;

        /**
         * <p>The instance ID of the destination database.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-******</p>
         */
        @NameInMap("DestinationEndpointInstanceID")
        public String destinationEndpointInstanceID;

        /**
         * <p>The region of the target instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("DestinationEndpointRegion")
        public String destinationEndpointRegion;

        /**
         * <p>The list of partitions.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("PartitionList")
        public String partitionList;

        /**
         * <p>The instance ID of the source database.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-*******</p>
         */
        @NameInMap("SourceEndpointInstanceID")
        public String sourceEndpointInstanceID;

        /**
         * <p>The region of the source database.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("SourceEndpointRegion")
        public String sourceEndpointRegion;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target table mode.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TargetTableMode")
        public String targetTableMode;

        public static DescribeApsJobDetailResponseBodyAPSJobDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeApsJobDetailResponseBodyAPSJobDetail self = new DescribeApsJobDetailResponseBodyAPSJobDetail();
            return TeaModel.build(map, self);
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setDbList(String dbList) {
            this.dbList = dbList;
            return this;
        }
        public String getDbList() {
            return this.dbList;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setDestinationEndpointInstanceID(String destinationEndpointInstanceID) {
            this.destinationEndpointInstanceID = destinationEndpointInstanceID;
            return this;
        }
        public String getDestinationEndpointInstanceID() {
            return this.destinationEndpointInstanceID;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setDestinationEndpointRegion(String destinationEndpointRegion) {
            this.destinationEndpointRegion = destinationEndpointRegion;
            return this;
        }
        public String getDestinationEndpointRegion() {
            return this.destinationEndpointRegion;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setPartitionList(String partitionList) {
            this.partitionList = partitionList;
            return this;
        }
        public String getPartitionList() {
            return this.partitionList;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setSourceEndpointInstanceID(String sourceEndpointInstanceID) {
            this.sourceEndpointInstanceID = sourceEndpointInstanceID;
            return this;
        }
        public String getSourceEndpointInstanceID() {
            return this.sourceEndpointInstanceID;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setSourceEndpointRegion(String sourceEndpointRegion) {
            this.sourceEndpointRegion = sourceEndpointRegion;
            return this;
        }
        public String getSourceEndpointRegion() {
            return this.sourceEndpointRegion;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeApsJobDetailResponseBodyAPSJobDetail setTargetTableMode(String targetTableMode) {
            this.targetTableMode = targetTableMode;
            return this;
        }
        public String getTargetTableMode() {
            return this.targetTableMode;
        }

    }

}
