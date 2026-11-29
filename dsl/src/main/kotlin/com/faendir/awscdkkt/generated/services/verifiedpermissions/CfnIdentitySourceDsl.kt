package com.faendir.awscdkkt.generated.services.verifiedpermissions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.verifiedpermissions.CfnIdentitySource
import software.amazon.awscdk.services.verifiedpermissions.CfnIdentitySourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentitySource(
  id: String,
  props: CfnIdentitySourceProps,
  initializer: @AwsCdkDsl CfnIdentitySource.() -> Unit = {},
): CfnIdentitySource = CfnIdentitySource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentitySource(id: String, initializer: @AwsCdkDsl CfnIdentitySource.Builder.() -> Unit = {}): CfnIdentitySource = CfnIdentitySource.Builder.create(this, id).apply(initializer).build()
