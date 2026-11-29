package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.CfnDBClusterEndpoint
import software.amazon.awscdk.services.rds.CfnDBClusterEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDBClusterEndpoint(
  id: String,
  props: CfnDBClusterEndpointProps,
  initializer: @AwsCdkDsl CfnDBClusterEndpoint.() -> Unit = {},
): CfnDBClusterEndpoint = CfnDBClusterEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDBClusterEndpoint(id: String, initializer: @AwsCdkDsl CfnDBClusterEndpoint.Builder.() -> Unit = {}): CfnDBClusterEndpoint = CfnDBClusterEndpoint.Builder.create(this, id).apply(initializer).build()
