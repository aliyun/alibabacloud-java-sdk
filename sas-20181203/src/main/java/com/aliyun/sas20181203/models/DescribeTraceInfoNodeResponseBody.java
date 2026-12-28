// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeTraceInfoNodeResponseBody extends TeaModel {
    /**
     * <p>The details of the tracing node.</p>
     */
    @NameInMap("Node")
    public DescribeTraceInfoNodeResponseBodyNode node;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>F35F45B0-5D6B-4238-BE02-A62DXXXXXXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeTraceInfoNodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeTraceInfoNodeResponseBody self = new DescribeTraceInfoNodeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeTraceInfoNodeResponseBody setNode(DescribeTraceInfoNodeResponseBodyNode node) {
        this.node = node;
        return this;
    }
    public DescribeTraceInfoNodeResponseBodyNode getNode() {
        return this.node;
    }

    public DescribeTraceInfoNodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeTraceInfoNodeResponseBodyNodePropertyList extends TeaModel {
        /**
         * <p>The name of the property.</p>
         * 
         * <strong>example:</strong>
         * <p>Incident</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the property.</p>
         * 
         * <strong>example:</strong>
         * <p>Alert</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeTraceInfoNodeResponseBodyNodePropertyList build(java.util.Map<String, ?> map) throws Exception {
            DescribeTraceInfoNodeResponseBodyNodePropertyList self = new DescribeTraceInfoNodeResponseBodyNodePropertyList();
            return TeaModel.build(map, self);
        }

        public DescribeTraceInfoNodeResponseBodyNodePropertyList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeTraceInfoNodeResponseBodyNodePropertyList setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeTraceInfoNodeResponseBodyNode extends TeaModel {
        /**
         * <p>The name of the tracing node.</p>
         * 
         * <strong>example:</strong>
         * <p>login</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The detailed properties of the tracing node.</p>
         */
        @NameInMap("PropertyList")
        public java.util.List<DescribeTraceInfoNodeResponseBodyNodePropertyList> propertyList;

        /**
         * <p>The type of the tracing node.</p>
         * 
         * <strong>example:</strong>
         * <p>Alert</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeTraceInfoNodeResponseBodyNode build(java.util.Map<String, ?> map) throws Exception {
            DescribeTraceInfoNodeResponseBodyNode self = new DescribeTraceInfoNodeResponseBodyNode();
            return TeaModel.build(map, self);
        }

        public DescribeTraceInfoNodeResponseBodyNode setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeTraceInfoNodeResponseBodyNode setPropertyList(java.util.List<DescribeTraceInfoNodeResponseBodyNodePropertyList> propertyList) {
            this.propertyList = propertyList;
            return this;
        }
        public java.util.List<DescribeTraceInfoNodeResponseBodyNodePropertyList> getPropertyList() {
            return this.propertyList;
        }

        public DescribeTraceInfoNodeResponseBodyNode setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
