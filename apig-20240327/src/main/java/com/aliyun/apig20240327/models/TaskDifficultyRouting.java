// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class TaskDifficultyRouting extends TeaModel {
    /**
     * <p>The target percentages for the economy, standard, and premium tiers. When specified, all three values must be provided and sum to 100. If omitted, the percentage is equally distributed among the three tiers.</p>
     */
    @NameInMap("tierShares")
    public TaskDifficultyRoutingTierShares tierShares;

    public static TaskDifficultyRouting build(java.util.Map<String, ?> map) throws Exception {
        TaskDifficultyRouting self = new TaskDifficultyRouting();
        return TeaModel.build(map, self);
    }

    public TaskDifficultyRouting setTierShares(TaskDifficultyRoutingTierShares tierShares) {
        this.tierShares = tierShares;
        return this;
    }
    public TaskDifficultyRoutingTierShares getTierShares() {
        return this.tierShares;
    }

    public static class TaskDifficultyRoutingTierShares extends TeaModel {
        /**
         * <p>The target percentage for the economy tier. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("economy")
        public Integer economy;

        /**
         * <p>The target percentage for the premium tier. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("premium")
        public Integer premium;

        /**
         * <p>The target percentage for the standard tier. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("standard")
        public Integer standard;

        public static TaskDifficultyRoutingTierShares build(java.util.Map<String, ?> map) throws Exception {
            TaskDifficultyRoutingTierShares self = new TaskDifficultyRoutingTierShares();
            return TeaModel.build(map, self);
        }

        public TaskDifficultyRoutingTierShares setEconomy(Integer economy) {
            this.economy = economy;
            return this;
        }
        public Integer getEconomy() {
            return this.economy;
        }

        public TaskDifficultyRoutingTierShares setPremium(Integer premium) {
            this.premium = premium;
            return this;
        }
        public Integer getPremium() {
            return this.premium;
        }

        public TaskDifficultyRoutingTierShares setStandard(Integer standard) {
            this.standard = standard;
            return this;
        }
        public Integer getStandard() {
            return this.standard;
        }

    }

}
