package com.faendir.awscdkkt.generated.services.dynamodb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.dynamodb.TableProps

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTableProps(initializer: @AwsCdkDsl TableProps.Builder.() -> Unit = {}): TableProps = TableProps.Builder().apply(initializer).build()
