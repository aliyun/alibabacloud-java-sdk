// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeParametersResponseBody extends TeaModel {
    /**
     * <p>The list of configuration parameters.</p>
     */
    @NameInMap("Parameters")
    public java.util.List<DescribeParametersResponseBodyParameters> parameters;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>62506167-D284-562A-B7C2-0A**********</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeParametersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeParametersResponseBody self = new DescribeParametersResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeParametersResponseBody setParameters(java.util.List<DescribeParametersResponseBodyParameters> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.List<DescribeParametersResponseBodyParameters> getParameters() {
        return this.parameters;
    }

    public DescribeParametersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeParametersResponseBodyParameters extends TeaModel {
        /**
         * <p>The current value of the configuration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10800000</p>
         */
        @NameInMap("CurrentValue")
        public String currentValue;

        /**
         * <p>Indicates whether the instance must be restarted. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The instance must be restarted.</li>
         * <li><strong>false</strong>: The instance does not need to be restarted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ForceRestartInstance")
        public String forceRestartInstance;

        /**
         * <p>Indicates whether the configuration parameter can be modified. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The parameter can be modified.</li>
         * <li><strong>false</strong>: The parameter cannot be modified.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsChangeableConfig")
        public String isChangeableConfig;

        /**
         * <p>The value range of the configuration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>[0-2147483647]</p>
         */
        @NameInMap("OptionalRange")
        public String optionalRange;

        /**
         * <p>The description of the configuration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Sets the maximum allowed duration of any statement，A value of 0 turns off the timeout.</p>
         */
        @NameInMap("ParameterDescription")
        public String parameterDescription;

        /**
         * <p>The name of the configuration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>statement_timeout</p>
         */
        @NameInMap("ParameterName")
        public String parameterName;

        /**
         * <p>The default value of the configuration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10800000</p>
         */
        @NameInMap("ParameterValue")
        public String parameterValue;

        public static DescribeParametersResponseBodyParameters build(java.util.Map<String, ?> map) throws Exception {
            DescribeParametersResponseBodyParameters self = new DescribeParametersResponseBodyParameters();
            return TeaModel.build(map, self);
        }

        public DescribeParametersResponseBodyParameters setCurrentValue(String currentValue) {
            this.currentValue = currentValue;
            return this;
        }
        public String getCurrentValue() {
            return this.currentValue;
        }

        public DescribeParametersResponseBodyParameters setForceRestartInstance(String forceRestartInstance) {
            this.forceRestartInstance = forceRestartInstance;
            return this;
        }
        public String getForceRestartInstance() {
            return this.forceRestartInstance;
        }

        public DescribeParametersResponseBodyParameters setIsChangeableConfig(String isChangeableConfig) {
            this.isChangeableConfig = isChangeableConfig;
            return this;
        }
        public String getIsChangeableConfig() {
            return this.isChangeableConfig;
        }

        public DescribeParametersResponseBodyParameters setOptionalRange(String optionalRange) {
            this.optionalRange = optionalRange;
            return this;
        }
        public String getOptionalRange() {
            return this.optionalRange;
        }

        public DescribeParametersResponseBodyParameters setParameterDescription(String parameterDescription) {
            this.parameterDescription = parameterDescription;
            return this;
        }
        public String getParameterDescription() {
            return this.parameterDescription;
        }

        public DescribeParametersResponseBodyParameters setParameterName(String parameterName) {
            this.parameterName = parameterName;
            return this;
        }
        public String getParameterName() {
            return this.parameterName;
        }

        public DescribeParametersResponseBodyParameters setParameterValue(String parameterValue) {
            this.parameterValue = parameterValue;
            return this;
        }
        public String getParameterValue() {
            return this.parameterValue;
        }

    }

}
