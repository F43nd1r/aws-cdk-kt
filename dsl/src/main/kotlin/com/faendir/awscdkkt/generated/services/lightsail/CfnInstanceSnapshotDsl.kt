package com.faendir.awscdkkt.generated.services.lightsail

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lightsail.CfnInstanceSnapshot
import software.amazon.awscdk.services.lightsail.CfnInstanceSnapshotProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceSnapshot(
  id: String,
  props: CfnInstanceSnapshotProps,
  initializer: @AwsCdkDsl CfnInstanceSnapshot.() -> Unit = {},
): CfnInstanceSnapshot = CfnInstanceSnapshot(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstanceSnapshot(id: String, initializer: @AwsCdkDsl CfnInstanceSnapshot.Builder.() -> Unit = {}): CfnInstanceSnapshot = CfnInstanceSnapshot.Builder.create(this, id).apply(initializer).build()
