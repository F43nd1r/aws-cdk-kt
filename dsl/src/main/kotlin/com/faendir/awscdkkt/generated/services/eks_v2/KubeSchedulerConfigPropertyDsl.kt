package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.CfnCluster

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildKubeSchedulerConfigProperty(initializer: @AwsCdkDsl CfnCluster.KubeSchedulerConfigProperty.Builder.() -> Unit = {}): CfnCluster.KubeSchedulerConfigProperty = CfnCluster.KubeSchedulerConfigProperty.Builder().apply(initializer).build()
