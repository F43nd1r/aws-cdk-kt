package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnUserPoolReplica
import software.amazon.awscdk.services.cognito.CfnUserPoolReplicaProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserPoolReplica(
  id: String,
  props: CfnUserPoolReplicaProps,
  initializer: @AwsCdkDsl CfnUserPoolReplica.() -> Unit = {},
): CfnUserPoolReplica = CfnUserPoolReplica(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserPoolReplica(id: String, initializer: @AwsCdkDsl CfnUserPoolReplica.Builder.() -> Unit = {}): CfnUserPoolReplica = CfnUserPoolReplica.Builder.create(this, id).apply(initializer).build()
