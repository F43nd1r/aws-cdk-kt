package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CrossAccountZoneDelegationRecord
import software.amazon.awscdk.services.route53.CrossAccountZoneDelegationRecordProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.crossAccountZoneDelegationRecord(
  id: String,
  props: CrossAccountZoneDelegationRecordProps,
  initializer: @AwsCdkDsl CrossAccountZoneDelegationRecord.() -> Unit = {},
): CrossAccountZoneDelegationRecord = CrossAccountZoneDelegationRecord(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCrossAccountZoneDelegationRecord(id: String, initializer: @AwsCdkDsl CrossAccountZoneDelegationRecord.Builder.() -> Unit = {}): CrossAccountZoneDelegationRecord = CrossAccountZoneDelegationRecord.Builder.create(this, id).apply(initializer).build()
