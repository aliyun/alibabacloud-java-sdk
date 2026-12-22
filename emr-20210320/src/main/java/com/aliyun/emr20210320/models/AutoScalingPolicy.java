// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class AutoScalingPolicy extends TeaModel {
    /**
     * <p>The maximum and minimum value constraints.</p>
     */
    @NameInMap("Constraints")
    public Constraints constraints;

    /**
     * <p>The list of elastic scaling rules.</p>
     */
    @NameInMap("ScalingRules")
    public java.util.List<ScalingRule> scalingRules;

    public static AutoScalingPolicy build(java.util.Map<String, ?> map) throws Exception {
        AutoScalingPolicy self = new AutoScalingPolicy();
        return TeaModel.build(map, self);
    }

    public AutoScalingPolicy setConstraints(Constraints constraints) {
        this.constraints = constraints;
        return this;
    }
    public Constraints getConstraints() {
        return this.constraints;
    }

    public AutoScalingPolicy setScalingRules(java.util.List<ScalingRule> scalingRules) {
        this.scalingRules = scalingRules;
        return this;
    }
    public java.util.List<ScalingRule> getScalingRules() {
        return this.scalingRules;
    }

    public static class Constraints extends TeaModel {
        /**
         * <p>The maximum value.</p>
         * 
         * <strong>example:</strong>
         * <p>2000</p>
         */
        @NameInMap("MaxCapacity")
        public Integer maxCapacity;

        /**
         * <p>The minimum value.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MinCapacity")
        public Integer minCapacity;

        public static Constraints build(java.util.Map<String, ?> map) throws Exception {
            Constraints self = new Constraints();
            return TeaModel.build(map, self);
        }

        public Constraints setMaxCapacity(Integer maxCapacity) {
            this.maxCapacity = maxCapacity;
            return this;
        }
        public Integer getMaxCapacity() {
            return this.maxCapacity;
        }

        public Constraints setMinCapacity(Integer minCapacity) {
            this.minCapacity = minCapacity;
            return this;
        }
        public Integer getMinCapacity() {
            return this.minCapacity;
        }

    }

}
